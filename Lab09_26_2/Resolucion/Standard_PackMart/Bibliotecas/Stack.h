//
// Created by arian on 21/11/2026.
//

#ifndef STANDARD_PACKMART_STACK_H
#define STANDARD_PACKMART_STACK_H
#include <vector>
#include "Product.h"


class Stack {
public:

    bool is_empty() const;
    void push(Product &product);

    Product pop();

private:
    vector<Product> products;
};


#endif //STANDARD_PACKMART_STACK_H
