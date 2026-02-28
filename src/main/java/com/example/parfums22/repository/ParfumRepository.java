package com.example.parfums22.repository;

import com.example.parfums22.entities.Genre;
import com.example.parfums22.entities.Parfum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ParfumRepository extends JpaRepository<Parfum, Long> {
    List<Parfum> findByNomParfum(String nom);
    List<Parfum> findByNomParfumContains(String nom);
    @Query("select p from Parfum p where p.nomParfum like %:nom% and p.prixParfum > :prix")
    List<Parfum> findByNomPrix(@Param("nom") String nom, @Param("prix") Double prix);
    @Query("select p from Parfum p where p.genre = ?1")
    List<Parfum> findByGenre(Genre genre);
    List<Parfum> findByGenreIdGen(int id);
    List<Parfum> findByOrderByNomParfumAsc();
    @Query("select p from Parfum p order by p.nomParfum ASC, p.prixParfum DESC")
    List<Parfum> trierParfumsNomsPrix();

}
