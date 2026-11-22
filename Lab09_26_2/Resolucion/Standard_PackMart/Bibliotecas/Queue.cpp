//
// Created by arian on 21/11/2026.
//

#include "Queue.h"

bool Queue::is_empty() const {
    return packages.empty();
}


void Queue::enqueue(const Package &package) {
    packages.push_back(package);
}


Package Queue::dequeue() {
    Package to_delete;
    to_delete = packages.front();
    packages.pop_front();
    return to_delete;
}