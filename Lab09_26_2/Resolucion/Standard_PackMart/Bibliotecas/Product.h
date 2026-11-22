//
// Created by arian on 21/11/2026.
//

#ifndef STANDARD_PACKMART_PRODUCT_H
#define STANDARD_PACKMART_PRODUCT_H
#include <iostream>
#include <iomanip>
#include <fstream>
using namespace std;

class Product {
public:
    Product();
    void initialize();
    Product(const Product &orig);
    void operator=(const Product &orig);
    virtual ~Product();

    string get_code() const;

    void set_code(const string &code);

    string get_name() const;

    void set_name(const string &name);

    double get_weight() const;

    void set_weight(double weight);

    double get_value() const;

    void set_value(double value);

private:
    string code;
    string name;
    double weight;
    double value;
};

void operator>>(ifstream &arch, Product &product);
void operator<<(ofstream &arch, Product &product);


#endif //STANDARD_PACKMART_PRODUCT_H
