#include <stdio.h>
#include <stdlib.h>
#include <pthread.h>
#include <semaphore.h>
#include <unistd.h>
#include <time.h>

#define REGULAR_CARS 10
#define AMBULANCES 2

typedef struct {
    int id;
    int direction; 
    int emergency;
} Vehicle;

static sem_t bridgeSlots;          
static sem_t directionTurnstile;   
static pthread_mutex_t stateLock = PTHREAD_MUTEX_INITIALIZER;
static pthread_cond_t stateChanged = PTHREAD_COND_INITIALIZER;

static int activeVehicles = 0;
static int currentDirection = -1;
static int emergencyWaiting = 0;
static int emergencyOnBridge = 0;

static const char *directionName(int d) {
    return d == 0 ? "Northbound" : "Southbound";
}

static void *crossBridge(void *arg) {
    Vehicle *v = (Vehicle *)arg;

    if (v->emergency) {
        pthread_mutex_lock(&stateLock);
        emergencyWaiting++;
        printf("AMBULANCE-%d arrived from %s: priority requested.\n",
               v->id, directionName(v->direction));
        pthread_cond_broadcast(&stateChanged);

        while (activeVehicles > 0 || emergencyOnBridge)
            pthread_cond_wait(&stateChanged, &stateLock);

        emergencyWaiting--;
        emergencyOnBridge = 1;
        activeVehicles = 1;
        currentDirection = v->direction;
        pthread_mutex_unlock(&stateLock);

        sem_wait(&bridgeSlots);
        printf("AMBULANCE-%d ENTERED bridge (%s) with priority.\n",
               v->id, directionName(v->direction));
        sleep(1);
        printf("AMBULANCE-%d LEFT bridge.\n", v->id);
        sem_post(&bridgeSlots);

        pthread_mutex_lock(&stateLock);
        activeVehicles = 0;
        currentDirection = -1;
        emergencyOnBridge = 0;
        pthread_cond_broadcast(&stateChanged);
        pthread_mutex_unlock(&stateLock);
        return NULL;
    }

    sem_wait(&directionTurnstile);
    pthread_mutex_lock(&stateLock);
    while (emergencyWaiting > 0 || emergencyOnBridge ||
           (activeVehicles > 0 && currentDirection != v->direction) ||
           activeVehicles >= 3) {
        printf("Car-%d (%s) WAITING.\n", v->id, directionName(v->direction));
        pthread_cond_wait(&stateChanged, &stateLock);
    }
    if (activeVehicles == 0) currentDirection = v->direction;
    activeVehicles++;
    pthread_mutex_unlock(&stateLock);
    sem_post(&directionTurnstile);

    sem_wait(&bridgeSlots);
    printf("Car-%d ENTERED bridge (%s). Vehicles on bridge=%d\n",
           v->id, directionName(v->direction), activeVehicles);
    usleep(300000);
    printf("Car-%d LEFT bridge.\n", v->id);
    sem_post(&bridgeSlots);

    pthread_mutex_lock(&stateLock);
    activeVehicles--;
    if (activeVehicles == 0) currentDirection = -1;
    pthread_cond_broadcast(&stateChanged);
    pthread_mutex_unlock(&stateLock);
    return NULL;
}

int main(void) {
    pthread_t threads[REGULAR_CARS + AMBULANCES];
    Vehicle vehicles[REGULAR_CARS + AMBULANCES];

    sem_init(&bridgeSlots, 0, 3);
    sem_init(&directionTurnstile, 0, 1);
    srand((unsigned int)time(NULL));

    for (int i = 0; i < REGULAR_CARS; i++) {
        vehicles[i].id = i + 1;
        vehicles[i].direction = (i < 5) ? 0 : 1;
        vehicles[i].emergency = 0;
        pthread_create(&threads[i], NULL, crossBridge, &vehicles[i]);
        usleep(50000);
    }

    for (int i = 0; i < AMBULANCES; i++) {
        int index = REGULAR_CARS + i;
        vehicles[index].id = i + 1;
        vehicles[index].direction = i % 2;
        vehicles[index].emergency = 1;
        usleep(150000);
        pthread_create(&threads[index], NULL, crossBridge, &vehicles[index]);
    }

    for (int i = 0; i < REGULAR_CARS + AMBULANCES; i++)
        pthread_join(threads[i], NULL);

    sem_destroy(&bridgeSlots);
    sem_destroy(&directionTurnstile);
    pthread_mutex_destroy(&stateLock);
    pthread_cond_destroy(&stateChanged);
    puts("Single-lane bridge simulation finished.");
    return 0;
}
