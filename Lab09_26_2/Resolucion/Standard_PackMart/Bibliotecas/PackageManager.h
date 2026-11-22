//
// Created by arian on 21/11/2026.
//

#ifndef STANDARD_PACKMART_PACKAGEMANAGER_H
#define STANDARD_PACKMART_PACKAGEMANAGER_H
#include "Queue.h"


class PackageManager {
public:
    void load_packages(const char*nombArch, const char* nombArch2);
    void listTheProducts(ifstream &arch2, bool &lifted, Package &package, int numberOfProducts);

    void process_dispatches();

    void line_up(ofstream &arch, int max, char delim);

    void headerPrinter(ofstream &archDispatch, ofstream &archPending);

private:

    Queue package_queue;
};


#endif //STANDARD_PACKMART_PACKAGEMANAGER_H
