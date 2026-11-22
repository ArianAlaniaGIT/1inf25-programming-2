//
// Created by arian on 21/11/2026.
//

#ifndef STANDARD_PACKMART_QUEUE_H
#define STANDARD_PACKMART_QUEUE_H
#include <list>

#include "Package.h"


class Queue {
public:

    bool is_empty() const;

    void enqueue(const Package &package);

    Package dequeue();

private:
    list<Package> packages;
};


#endif //STANDARD_PACKMART_QUEUE_H
