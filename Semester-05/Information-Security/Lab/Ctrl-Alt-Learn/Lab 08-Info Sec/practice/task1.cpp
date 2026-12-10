#include <iostream>
#include <string>
using namespace std;

string permute(string plaintext, int iptable[]) {
    string result = "";

    for (int i = 0; i < plaintext.size(); i++) {
        result += plaintext[iptable[i] - 1];
    }

    return result;
}

int main() {

    int iptable[8] = {2, 6, 3, 1, 4, 8, 5, 7};

    int ipinvtable[8] = {4, 1, 3, 5, 7, 2, 8, 6};

    string plaintext;

    cout << "Enter 8-bit plaintext: ";
    cin >> plaintext;

    string result = permute(plaintext, iptable);

    cout << "IP Result : " << result << endl;

    string L = result.substr(0, 4);
    string R = result.substr(4, 4);

    cout << "L = " << L << endl;
    cout << "R = " << R << endl;

    string original = permute(result, ipinvtable);

    cout << "After IP Inverse : " << original << endl;

    return 0;
}