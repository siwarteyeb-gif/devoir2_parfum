package com.example.parfums22;

import com.example.parfums22.entities.Genre;
import com.example.parfums22.entities.Parfum;
import com.example.parfums22.repository.ParfumRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.util.List;

@SpringBootTest
class Parfums22ApplicationTests {

    @Autowired
    private ParfumRepository parfumRepository;

    @Test
    void contextLoads() {
    }

    @Test
    public void testFindByNomParfum() {
        List<Parfum> parfs = parfumRepository.findByNomParfum("Sauvage");
        for (Parfum p : parfs) {
            System.out.println(p);
        }
    }

    @Test
    public void testFindByNomParfumContains() {
        List<Parfum> parfs = parfumRepository.findByNomParfumContains("Sauvage");
        for (Parfum p : parfs) {
            System.out.println(p);
        }
    }
    @Test
    public void testFindByNomPrix() {
        List<Parfum> parfs = parfumRepository.findByNomPrix("Le Male", 100.1);
        for (Parfum p : parfs) {
            System.out.println(p);
        }
    }
    @Test
    public void testFindByGenre() {
        Genre genre = new Genre();
        genre.setIdGen(2);
        List<Parfum> parfs = parfumRepository.findByGenre(genre);
        for (Parfum p : parfs) {
            System.out.println(p);
        }
    }
    @Test
    public void testFindByGenreId() {
        List<Parfum> parfs = parfumRepository.findByGenreIdGen(2);
        for (Parfum p : parfs) {
            System.out.println(p);
        }
    }
    @Test
    public void testFindByOrderByNomParfumAsc() {
        List<Parfum> parfs = parfumRepository.findByOrderByNomParfumAsc();
        for (Parfum p : parfs) {
            System.out.println(p);
        }
    }
    @Test
    public void testTrierParfumsNomsPrix() {
        List<Parfum> parfs = parfumRepository.trierParfumsNomsPrix();
        for (Parfum p : parfs) {
            System.out.println(p);
        }
    }

    @Test
    public void testDeleteParfum() {
        parfumRepository.deleteById(1L);
    }

    @Test
    public void testListerTousParfums() {
        List<Parfum> parfs = parfumRepository.findAll();
        for (Parfum p : parfs) {
            System.out.println(p);
        }
    }

    @Test
    public void testUpdateParfum() {
        Parfum parf = parfumRepository.findById(1L).orElse(null);
        if (parf != null) {
            parf.setPrixParfum(299.50);                      // ✅ double
            parf.setDateCreation(LocalDate.of(2025, 1, 10)); // ✅ dateCreation
            parfumRepository.save(parf);
            System.out.println("Parfum mis à jour : " + parf);
        }
    }
}