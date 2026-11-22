//
// Created by arian on 21/11/2026.
//

#ifndef STANDARD_PACKMART_PACKAGE_H
#define STANDARD_PACKMART_PACKAGE_H
#include "Stack.h"


class Package {
public:
    Package();
    void initialize();

    Package(const Package &orig);

    void operator=(const Package &orig);

    string get_code() const;

    void set_code(const string &code);

    double get_distance() const;

    void set_distance(double distance);

    Stack get_products() const;

    void set_products(const Stack &products);

    string get_type() const;

    void set_type(const string &type);

    double get_total_weight() const;

    void set_total_weight(double total_weight);

    double get_total_value() const;

    void set_total_value(double total_value);

    bool can_dispatch() const;

    double calculate_cost() const;

    void toUppercase(string &word);

private:
    string code;
    double distance;
    Stack products;
    string type;
    double total_weight;
    double total_value;
};

void operator>>(ifstream &arch, Package &package);
void operator<<(ofstream &arch, Package &package);

#endif //STANDARD_PACKMART_PACKAGE_H
