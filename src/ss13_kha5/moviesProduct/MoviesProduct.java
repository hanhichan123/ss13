package ss13_kha5.moviesProduct;

import java.util.Scanner;

public class MoviesProduct {
    private int movieID;
    private String movieTitle;
    private String movieDirector;
    private int movieYear;

    public MoviesProduct() {
    }

    public MoviesProduct(int movieID, String movieTitle, String movieDirector, int movieYear) {
        this.movieID = movieID;
        this.movieTitle = movieTitle;
        this.movieDirector = movieDirector;
        this.movieYear = movieYear;
    }

    public int getMovieID() {
        return movieID;
    }

    public void setMovieID(int movieID) {
        this.movieID = movieID;
    }

    public String getMovieTitle() {
        return movieTitle;
    }

    public void setMovieTitle(String movieTitle) {
        this.movieTitle = movieTitle;
    }

    public String getMovieDirector() {
        return movieDirector;
    }

    public void setMovieDirector(String movieDirector) {
        this.movieDirector = movieDirector;
    }

    public int getMovieYear() {
        return movieYear;
    }

    public void setMovieYear(int movieYear) {
        this.movieYear = movieYear;
    }
    public void inputData(Scanner sc) {
        while(true) {
            System.out.println("Nhập vào tên phim : ");
            String movieName =  sc.nextLine().trim();
            if(movieName.isEmpty()){
                System.err.println("Tên phim không được để trống !!");
            } else {
                System.out.println("Thêm tên phim thành công");
                break;
            }

        }
        while(true) {
            System.out.println("Nhập vào tên đạo diễn : ");
            String movieDirector =  sc.nextLine().trim();
            if(movieDirector.isEmpty()){
                System.err.println("Tên dạo diễn không được để trống !!!");
            } else {
                System.out.println("Nhập vào tên đạo diễn thành công ");
                break;
            }
        }
        while(true) {
            try {
                System.out.println("Nhập vào năm sản xuất : ");
                int year = Integer.parseInt(sc.nextLine().trim());
                if (year <= 0) {
                    System.err.println("Năm sản xuất phải lớn hơn 0");
                } else {
                    System.out.println("Nhập vào năm sản xuất thành công ");
                }
            } catch (Exception e) {
                System.err.println("Vui lòng nhập số hợp lệ !!!");
            }

        }

    }
    public void displayData() {
        System.out.println("Mã phim : " + this.movieID);
        System.out.println("Tên phim : " + this.movieTitle);
        System.out.println("Tên đạo diễn : " + this.movieDirector);
        System.out.println("Năm sản xuất : " + this.movieYear);
    }
}
