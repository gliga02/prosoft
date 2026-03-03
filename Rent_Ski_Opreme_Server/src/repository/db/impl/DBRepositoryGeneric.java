/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository.db.impl;

import domen.ApstraktniDomenskiObjekat;
import domen.Rezervacija;
import domen.StavkaRezervacije;
import java.util.List;
import repository.db.DBRepository;
import java.sql.Statement;
import java.sql.ResultSet;
import repository.db.DBConnectionFactory;

/**
 *
 * @author djordje
 */
public class DBRepositoryGeneric implements DBRepository<ApstraktniDomenskiObjekat>{

    @Override
    public List<ApstraktniDomenskiObjekat> getAll(ApstraktniDomenskiObjekat param, String uslov) throws Exception {
        try {
            String query = "SELECT * FROM " + param.vratiNazivTabele();
            System.out.println(query);
            if (uslov != null && !uslov.isEmpty()) {
                query += " WHERE " + uslov;
            }
            
            Statement st = DBConnectionFactory.getInstance().getConnection().createStatement();
            ResultSet rs = st.executeQuery(query);
            List<ApstraktniDomenskiObjekat> objekti = param.vratiListu(rs);
            rs.close();
            st.close();
            return objekti;
        } catch (Exception ex) {
            throw ex;
        }
    }

    @Override
    public List<ApstraktniDomenskiObjekat> getAllWithJoin(ApstraktniDomenskiObjekat param, String uslov) throws Exception {
        try {
            String query = "SELECT " + param.vratiKoloneZaJoin() + " FROM " + param.vratiNazivTabele() + " " + param.vratiNazivTabeleZaJoin();
            System.out.println(query);
            if (uslov != null && !uslov.isEmpty()) {
                query += " WHERE " + uslov;
            }
            Statement st = DBConnectionFactory.getInstance().getConnection().createStatement();
            ResultSet rs = st.executeQuery(query);
            List<ApstraktniDomenskiObjekat> objekti = param.vratiListu(rs);
            rs.close();
            st.close();
            return objekti;
        } catch (Exception ex) {
            throw ex;
        }
    }

    @Override
    public void add(ApstraktniDomenskiObjekat param) throws Exception {
        String upit = "INSERT INTO " + param.vratiNazivTabele() + " (" + param.vratiKoloneZaUbacivanje() + ") VALUES (" + param.vratiVrednostiZaUbacivanje() + ")";
        System.out.println(upit);
        Statement st = DBConnectionFactory.getInstance().getConnection().createStatement();
        st.executeUpdate(upit);
        st.close();
    }

    @Override
    public void edit(ApstraktniDomenskiObjekat param) throws Exception {
        String upit = "UPDATE " + param.vratiNazivTabele() + " SET " + param.vratiVrednostiZaIzmenu() + " WHERE " + param.vratiPrimarniKljuc();
        System.out.println(upit);
        Statement st = DBConnectionFactory.getInstance().getConnection().createStatement();
        st.executeUpdate(upit);
        st.close();
    }

    @Override
    public void delete(ApstraktniDomenskiObjekat param) throws Exception {
        String upit = "DELETE FROM " + param.vratiNazivTabele() + " WHERE " + param.vratiPrimarniKljuc();
        System.out.println(upit);
        Statement st = DBConnectionFactory.getInstance().getConnection().createStatement();
        st.executeUpdate(upit);
        st.close();
    }

    @Override
    public void addComplex(ApstraktniDomenskiObjekat param, List<ApstraktniDomenskiObjekat> listaPovezanih) throws Exception {
        try {
            Rezervacija rezervacija = (Rezervacija) param;
            String upitRezervacija = "INSERT INTO " + rezervacija.vratiNazivTabele() + " (" + rezervacija.vratiKoloneZaUbacivanje() + ") VALUES (" + rezervacija.vratiVrednostiZaUbacivanje() + ")";
            Statement statement = DBConnectionFactory.getInstance().getConnection().createStatement();
            statement.executeUpdate(upitRezervacija, Statement.RETURN_GENERATED_KEYS);
            ResultSet rs = statement.getGeneratedKeys();
            if (rs.next()) {
                long generatedId = rs.getLong(1);
                rezervacija.setSifraRezervacije(generatedId);
            }
            rs.close();
            statement.close();
            for (ApstraktniDomenskiObjekat povezaniObjekat : listaPovezanih) {
                StavkaRezervacije stavka = (StavkaRezervacije) povezaniObjekat;
                stavka.setRezervacija(rezervacija);
                String upitStavka = "INSERT INTO " + stavka.vratiNazivTabele() + " (" + stavka.vratiKoloneZaUbacivanje() + ") VALUES (" + stavka.vratiVrednostiZaUbacivanje() + ")";
                Statement stavkaStatement = DBConnectionFactory.getInstance().getConnection().createStatement();
                stavkaStatement.executeUpdate(upitStavka);
                stavkaStatement.close();
            }
        } catch (Exception ex) {
            DBConnectionFactory.getInstance().getConnection().rollback();
            throw ex;
        }
    }

    @Override
    public List<ApstraktniDomenskiObjekat> getAll() {
        throw new UnsupportedOperationException("Not supported yet."); 
    }
}
