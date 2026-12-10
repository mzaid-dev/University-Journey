
#include <iostream>
#include <string>
using namespace std;

string leftShift(string s, int n) {

    string result = "";

    for (int i = n; i < s.size(); i++) {
        result += s[i];
    }

    for (int i = 0; i < n; i++) {
        result += s[i];
    }

    return result;
}

int main() {

    int shift[16] = {
        1, 1, 2, 2, 2, 2, 2, 2,
        1, 2, 2, 2, 2, 2, 2, 1
    };

    string C, D;

    cout << "Enter C0 (28 bits): ";
    cin >> C;

    cout << "Enter D0 (28 bits): ";
    cin >> D;

    int totalShift = 0;

    for (int i = 0; i < 16; i++) {

        C = leftShift(C, shift[i]);

        D = leftShift(D, shift[i]);

        totalShift += shift[i];

        cout << "\nRound: " << i + 1 << endl;

        cout << "Shift: " << shift[i] << endl;

        cout << "C: " << C << endl;

        cout << "D: " << D << endl;
    }

    cout << "\nTotal Shifts: " << totalShift << endl;

    cout << "C16: " << C << endl;

    cout << "D16: " << D << endl;

    return 0;
}
