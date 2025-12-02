package com.example.springkadaitodo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity                       // ① このクラスはDBのテーブルと対応してますよ、という印
@Table(name = "todos")        // ② 対応するテーブル名
public class ToDo {

    @Id                                           // ③ 主キーのカラム
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // ④ AUTO_INCREMENT と対応
    private Integer id;                           // ⑤ id INT ...

    private String title;     // ⑥ title VARCHAR(50)
    private String priority;  // ⑦ priority ENUM(...) → Java側では String でOK
    private String status;    // ⑧ status  ENUM(...) → これも String

    // ⑨ 引数なしコンストラクタ（JPA が使うので必須）
    public ToDo() {
    }

    // ⑩ ゲッター・セッター（フィールドにアクセスするため）
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }

    public String getPriority() {
        return priority;
    }
    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
}
