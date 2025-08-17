package com.turkcell.repository;

import java.util.List;

public interface IRepository<T>

{
    T findById(int id);              // id ile tek kayıt bulur
    List<T> findAll();               // tüm kayıtları listeler
    void save(T t);                  // yeni kayıt ekler veya var olanı günceller
    boolean existsById(int id);      // bu id’ye sahip kayıt var mı kontrol eder
    int count();                     // toplam kaç kayıt var döner
}
