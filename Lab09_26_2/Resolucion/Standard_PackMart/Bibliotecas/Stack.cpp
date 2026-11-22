//
// Created by arian on 21/11/2026.
//

#include "Stack.h"

bool Stack::is_empty() const {
    return products.empty();
}

void Stack::push(Product &product) {
    products.push_back(product);
}

Product Stack::pop() {
    Product to_delete;
    to_delete = products.back();
    products.pop_back();
    return to_delete;
}