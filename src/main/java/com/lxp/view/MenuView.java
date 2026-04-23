package com.lxp.view;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MenuView {
    /**
     * 옵션 목록을 저장하기 위한 필드 변수
     */
    private final List<Option> optionList = new ArrayList<>();

    /**
     * 유저 입력을 받기 위한 Scanner 객체를 저장하기 위한 필드 변수
     */
    private final Scanner scanner;

    /**
     * 메뉴 타이틀을 저장하기 위한 필드 변수
     */
    private String menuTitle;

    /**
     * 생성자에서 Scanner 객체를 주입받음
     *
     * @param scanner 유저 입력을 받기 위한 Scanner 객체
     */
    public MenuView(Scanner scanner) {
        this.scanner = scanner;
    }

    public void setMenuTitle(String value) {
        menuTitle = value;
    }

    public void addOption(Option option) {
        optionList.add(option);
    }

    public void showMenu() {
        while (true) {
            System.out.println();
            System.out.println(menuTitle);

            int optionCount = optionList.size();
            for (int i = 0; i < optionCount; i++) {
                System.out.printf("%d. %s%n", i + 1, optionList.get(i).name());
            }
            System.out.println("q. 종료/이전으로");
            System.out.print("입력: ");

            String userInput = scanner.nextLine();
            if (userInput.equals("q")) {
                break;
            }

            Option option;
            try {
                int userOption = Integer.parseInt(userInput) - 1;
                option = optionList.get(userOption);
            } catch (NumberFormatException e) {
                System.out.println("잘못된 입력입니다. 숫자를 입력해주세요.");
                continue;
            } catch (IndexOutOfBoundsException e) {
                System.out.println("잘못된 입력입니다. 메뉴에 있는 번호를 입력해주세요.");
                continue;
            }

            option.action().run();
        }
    }
}
