//
// Created by arian on 21/11/2026.
//

#include "Package.h"

Package::Package() {
    initialize();
}

void Package::initialize() {
    code = "";
    distance = 0.0;
    type = "";
    total_weight = 0.0;
    total_value = 0.0;
}

Package::Package(const Package &orig) {
    initialize();
    *this = orig;
}

void Package::operator=(const Package &orig) {
    code = orig.code;
    distance = orig.distance;
    type  = orig.type;
    total_weight = orig.total_weight;
    total_value = orig.total_value;
    products = orig.products;
}

string Package::get_code() const {
    return code;
}

void Package::set_code(const string &code) {
    this->code = code;
}

double Package::get_distance() const {
    return distance;
}

void Package::set_distance(double distance) {
    this->distance = distance;
}

Stack Package::get_products() const {
    return products;
}

void Package::set_products(const Stack &products) {
    this->products = products;
}

string Package::get_type() const {
    return type;
}

void Package::set_type(const string &type) {
    this->type = type;
}

double Package::get_total_weight() const {
    return total_weight;
}

void Package::set_total_weight(double total_weight) {
    this->total_weight = total_weight;
}

double Package::get_total_value() const {
    return total_value;
}

void Package::set_total_value(double total_value) {
    this->total_value = total_value;
}

bool Package::can_dispatch() const {
    return total_weight <= 20 and distance <= 500;
}

double Package::calculate_cost() const {
    return 10 + 2*total_weight + 0.05*distance;
}

void operator>>(ifstream &arch, Package &package) {
    char characterString1[100]{}, characterString2[100]{};
    arch.getline(characterString1, 100,',');
    if (arch.eof()) return;
    package.set_type(characterString1);
    arch.getline(characterString2, 100,',');
    package.set_code(characterString2);

    double dist;
    arch>>dist;
    arch.get();
    package.set_distance(dist);
}

void Package::toUppercase(string &word) {
    for (char &c : word) {
        if (c >= 'a' && c <= 'z') {
            c -= 'a' - 'A';
        }
    }
}

void operator<<(ofstream &arch, Package &package) {
    string type = package.get_type();
    package.toUppercase(type);
    arch<<"PACKAGE TYPE: "<<type<<endl;
    arch<<"Package: "<<package.get_code()<<endl;
    arch<<"Distance: "<<package.get_distance()<<" km"<<endl;
    arch<<"Total Weight: "<<package.get_total_weight()<<" kg"<<endl;
    arch<<"Total Value: S/."<<package.get_total_value()<<endl;
    arch<<"Shipping cost: S/."<<package.calculate_cost()<<endl;
    if (package.can_dispatch()) {
        arch<<"Status: DISPATCHED"<<endl;
    } else {
        arch<<"Status: PENDING"<<endl;
    }
    arch<<endl<<"Products:"<<endl<<"Code"
    <<setw(10)<<"Name"<<setw(20)<<"Weight"<<setw(12)<<"Value"<<endl;
    Stack products = package.get_products();
    while (not products.is_empty()) {
        Product product = products.pop();
        arch<<product;
    }
}