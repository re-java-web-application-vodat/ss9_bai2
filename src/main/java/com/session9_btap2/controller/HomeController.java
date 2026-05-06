package com.session9_btap2.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    /**
     * Sửa lỗi 400 Bad Request bằng cách thêm defaultValue.
     * Khi khách truy cập lần đầu (chưa có cookie 'guest_name'),
     * biến guestName sẽ tự động nhận giá trị "Khách lạ".
     */
    @GetMapping("/home")
    public String homePage(
            @CookieValue(value = "guest_name", defaultValue = "Khách lạ") String guestName,
            Model model
    ) {
        // Logic kiểm tra logic nghiệp vụ
        if (guestName.equals("Khách lạ")) {
            model.addAttribute("msg", "Chào khách lạ!");
        } else {
            model.addAttribute("msg", "Chào mừng " + guestName + " trở lại!");
        }

        // Trả về tên file HTML giao diện
        return "home-page";
    }
}