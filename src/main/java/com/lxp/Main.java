package com.lxp;

import com.lxp.config.JdbcConnection;
import com.lxp.view.MenuView;
import com.lxp.view.Option;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // 메뉴 구성
        MenuView rootMenu = buildMenu();

        System.out.println("Connecting to database...");

        try (Connection connection = JdbcConnection.getConnection()) {
            System.out.println("Connection established: " + connection);

            rootMenu.showMenu();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private static MenuView buildMenu() {
        MenuView rootMenu = new MenuView(scanner);
        rootMenu.setMenuTitle("[메인 메뉴]");

        rootMenu.addOption(new Option("강의 조회", () -> {
            System.out.println("강의 조회");
        }));

        rootMenu.addOption(new Option("강의 수정", () -> {
            System.out.println("강의 수정");
        }));

        return rootMenu;
    }
}
