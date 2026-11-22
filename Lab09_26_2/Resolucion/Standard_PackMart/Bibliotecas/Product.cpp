//
// Created by arian on 21/11/2026.
//

#include "Product.h"

Product::Product() {
    initialize();
}


void Product::initialize() {
    code = "";
    name = "";
    weight = 0.0;
    value = 0.0;
}

Product::Product(const Product &orig) {
    initialize();
    *this=orig;
}

void Product::operator=(const Product &orig) {
    code = orig.code;
    name = orig.name;
    weight = orig.weight;
    value = orig.value;
}

Product::~Product() {
}

string Product::get_code() const {
    return code;
}

void Product::set_code(const string &code) {
    this->code = code;
}

string Product::get_name() const {
    return name;
}

void Product::set_name(const string &name) {
    this->name = name;
}

double Product::get_weight() const {
    return weight;
}

void Product::set_weight(double weight) {
    this->weight = weight;
}

double Product::get_value() const {
    return value;
}

void Product::set_value(double value) {
    this->value = value;
}

void operator>>(ifstream &arch, Product &product) {
    char code1[100]{}, code2[100]{}, code3[100]{};
    double weight, value;

    arch.getline(code1,100,',');
    if (arch.eof()) return;
    arch.getline(code2,100,',');
    product.set_code(code2);
    arch.getline(code3,100,',');
    product.set_name(code3);
    arch>>weight;
    product.set_weight(weight);
    arch.get();
    arch>>value;
    product.set_value(value);
    arch.get();
}

void operator<<(ofstream &arch, Product &product) {
    string code, name;
    code = product.get_code();
    name = product.get_name();

    arch<<left<<setw(10)<<code<<setw(10)<<name<<right<<
        setw(14)<<product.get_weight()<<setw(12)<<product.get_value()<<endl;
}