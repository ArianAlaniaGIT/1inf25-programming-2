//
// Created by arian on 21/11/2026.
//

#include "PackageManager.h"

void PackageManager::load_packages(const char *nombArch1, const char*nombArch2) {
    ifstream arch(nombArch1,ios::in);
    if (not arch.is_open()) {
        cout<<"ERROR: An error occurred while loading the packages."<<endl;
        exit(1);
    }
    ifstream arch2(nombArch2,ios::in);
    if (not arch2.is_open()) {
        cout<<"ERROR: An error occurred while loading the products."<<endl;
        exit(1);
    }
    Package package;
    while (true) {
        arch>>package;
        if (arch.eof()) break;
        int numberOfProducts;
        arch>>numberOfProducts;
        arch.get();
        bool lifted = true;

        listTheProducts(arch2,lifted,package,numberOfProducts);
        if (lifted) package_queue.enqueue(package);
    }
}

void PackageManager::listTheProducts(ifstream &arch2,
    bool &lifted, Package &package, int numberOfProducts) {
    for (int i = 0; i < numberOfProducts; i++) {
        Product product;
        arch2>>product;
        if (arch2.eof()) {
            lifted = false;
            break;
        }

        double totalW = package.get_total_weight();
        totalW += product.get_weight();
        double totalV = package.get_total_value();
        totalV += product.get_value();
        package.set_total_weight(totalW);
        package.set_total_value(totalV);
        Stack stack = package.get_products();
        stack.push(product);
        package.set_products(stack);
    }
}

void PackageManager::process_dispatches() {
    ofstream archDispatch("ReportFiles/dispatch.txt",ios::out);
    if (not archDispatch.is_open()) {
        cout<<"ERROR: An error occurred while generating the dispatch report."<<endl;
        exit(1);
    }
    ofstream archPending("ReportFiles/pending.txt",ios::out);
    if (not archPending.is_open()) {
        cout<<"ERROR: An error occurred while generating the pending report."<<endl;
        exit(1);
    }
    headerPrinter(archDispatch,archPending);
    int counterDispatch = 0, counterPending = 0;
    while (not package_queue.is_empty()) {
        Package package = package_queue.dequeue();
        if (package.can_dispatch()) {
            archDispatch<<package;
            line_up(archDispatch,61,'-');
            counterDispatch++;
        } else {
            archPending<<package;
            line_up(archPending,61,'-');
            counterPending++;
        }
    }
    archDispatch<<"TOTAL DISPATCHED PACKAGES: "<<counterDispatch<<endl;
    archPending<<"TOTAL PENDING PACKAGES: "<<counterPending<<endl;
}

void PackageManager::line_up(ofstream &arch, int max, char delim) {
    for (int i = 0; i < max; i++) {
        arch<<delim;
    }
    arch<<endl;
}

void PackageManager::headerPrinter(ofstream &archDispatch, ofstream &archPending) {
    for (int i = 0; i < 20; i++) archDispatch<<"=";
    archDispatch<<" DISPATCHED PACKAGES ";
    for (int i = 0; i < 20; i++) archDispatch<<"=";
    archDispatch<<endl;

    for (int i = 0; i < 20; i++) archPending<<"=";
    archPending<<" PENDING PACKAGES ";
    for (int i = 0; i < 20; i++) archPending<<"=";
    archPending<<endl;

    archDispatch.precision(2);archDispatch<<fixed;
    archPending.precision(2);archPending<<fixed;
}