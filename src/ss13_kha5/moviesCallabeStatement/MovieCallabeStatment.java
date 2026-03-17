package ss13_kha5.moviesCallabeStatement;

import ss13_kha5.moviesConnectionDB.MovieConnectionDB;
import ss13_kha5.moviesProduct.MoviesProduct;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class MovieCallabeStatment {
    public static boolean addMovie(MoviesProduct moviesProduct) {
        Connection conn =  null;
        CallableStatement stmt = null;
        try {
            conn = MovieConnectionDB.getConnection();
            conn.setAutoCommit(false);
            stmt = conn.prepareCall("{call add_movie(?,?,?)}") ;
            stmt.setString(1,moviesProduct.getMovieTitle());
            stmt.setString(2,moviesProduct.getMovieDirector());
            stmt.setInt(3,moviesProduct.getMovieYear());
            stmt.executeUpdate();
            conn.commit();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            MovieConnectionDB.closeConnection(conn);
        }
        return true;
    }
    public static List<MoviesProduct>  getMovies() {
        Connection conn =  null;
        CallableStatement stmt = null;
        List<MoviesProduct>  movies = new ArrayList<>();
        try {
            conn = MovieConnectionDB.getConnection();
            stmt = conn.prepareCall("{call list_movies()}");
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                MoviesProduct moviesProduct = new MoviesProduct();
                moviesProduct.setMovieID(rs.getInt("id"));
                moviesProduct.setMovieTitle(rs.getString("title"));
                moviesProduct.setMovieDirector(rs.getString("director"));
                moviesProduct.setMovieYear(rs.getInt("year"));
                movies.add(moviesProduct);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            MovieConnectionDB.closeConnection(conn);
        }
        return movies;
    }

}
