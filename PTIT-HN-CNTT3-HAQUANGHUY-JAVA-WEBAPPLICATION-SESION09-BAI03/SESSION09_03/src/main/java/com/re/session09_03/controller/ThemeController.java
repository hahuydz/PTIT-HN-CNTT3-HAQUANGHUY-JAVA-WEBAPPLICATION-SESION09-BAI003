package com.re.session09_03.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

//Phần 1 - Báo cáo phân tích (I/O) và Thiết kế giải pháp:
//Xác định công cụ cần dùng (Cookie hay Session?). Giải thích tại sao không dùng cái còn lại.
//Làm thế nào để chặn bẫy dữ liệu XSS do Hacker nhòm ngó thông qua JavaScript?
/*Giải thích:
Nên dùng Cookei:
    Dữ liệu cần tồn tại lâu (ví dụ: sản phẩm đã xem)
    Cookie lưu ở trình duyệt → không mất khi tắt máy
    Session lưu ở server → mất khi hết session / đóng trình duyệt
Không dùng Session:
    Chỉ lưu tạm thời
    Không phù hợp với dữ liệu cần giữ lâu

Cách chống XSS -> cookei.setHttpOnly(true) -> JavaScript sẽ không thể đọc được cookei
*/
@Controller
public class ThemeController {
    @GetMapping({"/", "/theme"})
    public String viewHome() {
        return "theme-page";
    }
}