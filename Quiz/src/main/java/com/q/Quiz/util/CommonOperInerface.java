package com.q.Quiz.util;

import com.q.Quiz.common.InsertDataTable;
import org.hibernate.SessionFactory;

import java.util.List;

public interface CommonOperInerface {
    List executeAllSelectQuery(String query, SessionFactory connection);
   boolean insertIntoTable(List<InsertDataTable> Tablecolumesaaa,String tableName, SessionFactory connection);
    public boolean updateIntoTable(String Query, SessionFactory connection);
}
