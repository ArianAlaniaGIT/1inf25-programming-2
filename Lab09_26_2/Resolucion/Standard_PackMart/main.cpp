#include <iostream>
#include "Bibliotecas/PackageManager.h"
using namespace std;

int main() {
    PackageManager packMart;
    packMart.load_packages("DataFiles/packages.csv","DataFiles/products.csv");
    packMart.process_dispatches();

    return 0;
}
