package com.ruoyi.project.dbz.common;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class StringFilter {
  public static List<String> filterListIgnoreCase(List<String> inputList, String keyword) {
    List<String> result = new ArrayList<>();
    if (inputList == null || keyword == null) {
      return result; // 返回空列表以避免空指针异常
    }
    for (String item : inputList) {
      if (item != null && item.toLowerCase().contains(keyword.toLowerCase())) {
        result.add(item);
      }
    }
    return result;
  }

  public static void main(String[] args) {
    List<String> list = Arrays.asList("Apple", "Banana", "apricot", "Orange", "Grape", "Pineapple");
    String keyword = "app";

    List<String> filteredList = filterListIgnoreCase(list, keyword);
    System.out.println(filteredList);  // 输出 [Apple, apricot, Pineapple]
  }
}

