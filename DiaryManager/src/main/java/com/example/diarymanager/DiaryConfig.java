package com.example.diarymanager;

import java.io.Serializable;

public class DiaryConfig implements Serializable {
    private static final long serialVersionUID = 1L;
    private String ownerName;

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }
}
