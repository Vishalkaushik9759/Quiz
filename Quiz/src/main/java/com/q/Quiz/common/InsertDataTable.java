package com.q.Quiz.common;


public class InsertDataTable {
    private String colName;
    private Object dataName;
    public String getColName() {
        return colName;
    }
    public void setColName(String colName) {
        this.colName = colName;
    }
    public Object getDataName() {
        return dataName;
    }
    public void setDataName(Object dataName) {
        this.dataName = dataName;
    }
    @Override
    public String toString() {
        return "col:"+getColName()+" Data:"+getDataName();
    }
}
