package com.q.Quiz.util;

import com.q.Quiz.common.InsertDataTable;
import org.hibernate.SessionFactory;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.exception.SQLGrammarException;
import org.hibernate.query.Query;

import java.util.List;

public class CreateTable implements CommonOperInerface{
    public List executeAllSelectQuery(String query, SessionFactory connection)
    {

        List Data = null;
        Session session = null;

        if (connection != null)
        {
            try
            {
                session = connection.getCurrentSession();
                Data = session.createNativeQuery(query).list();
                session.flush();
                session.clear();

            }
            catch (SQLGrammarException ex)
            {
                ex.printStackTrace();
            }
            catch (Exception ex)
            {
                ex.printStackTrace();
            }
        }

        return Data;
    }
    public boolean insertIntoTable(List<InsertDataTable> Tablecolumesaaa,String tableName, SessionFactory connection)
    {

        boolean flage = false;

        StringBuilder Query = new StringBuilder("INSERT INTO " + tableName + " (");
        int i = 1;
        for (InsertDataTable h : Tablecolumesaaa)
        {
            if (i < Tablecolumesaaa.size())
                Query.append(h.getColName() + ", ");
            else
                Query.append(h.getColName() + ")");
            i++;
        }
        Query.append(" VALUES (");
        i = 1;
        for (InsertDataTable h : Tablecolumesaaa)
        {
            if (i < Tablecolumesaaa.size())
                Query.append("?, ");
            else
                Query.append("?)");
            i++;
        }

        Session session = null;
        Transaction transaction = null;
        try
        {
            session = connection.getCurrentSession();
            Query query = session.createNativeQuery(Query.toString());
            i = 1;
            for (InsertDataTable h : Tablecolumesaaa)
            {
                query.setParameter(i, h.getDataName());
                i++;
            }
            query.executeUpdate();
            flage=true;
        }
        catch (Exception ex)
        {
            ex.printStackTrace();
        }
        return flage;

    }
    public boolean updateIntoTable(String Query, SessionFactory connection)
    {

        boolean flage = false;
        Session session = null;
        Transaction transaction = null;
        try
        {
            session = connection.getCurrentSession();
            Query query = session.createNativeQuery(Query.toString());
            query.executeUpdate();
            flage=true;
        }
        catch (Exception ex)
        {
            ex.printStackTrace();
        }
        return flage;

    }

}
