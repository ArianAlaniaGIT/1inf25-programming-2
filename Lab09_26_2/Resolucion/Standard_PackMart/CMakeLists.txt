cmake_minimum_required(VERSION 4.4)
project(Standard_PackMart)

set(CMAKE_CXX_STANDARD 20)

add_executable(Standard_PackMart main.cpp
        Bibliotecas/Product.cpp
        Bibliotecas/Product.h
        Bibliotecas/Stack.cpp
        Bibliotecas/Stack.h
        Bibliotecas/Package.cpp
        Bibliotecas/Package.h
        Bibliotecas/Queue.cpp
        Bibliotecas/Queue.h
        Bibliotecas/PackageManager.cpp
        Bibliotecas/PackageManager.h)
