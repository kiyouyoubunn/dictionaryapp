package dao;

import java.util.List;

import entity.Word;

public interface WordDao {

    void insert(Word word);

    void update(Word word);

    void delete(int id);

    Word findById(int id);

    Word findByWord(String word);

    List<Word> findAll();

}
