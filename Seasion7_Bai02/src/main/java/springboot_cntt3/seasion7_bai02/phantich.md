# Phân tích bài 2

Trong AOP, @Before Advice sẽ chạy trước phương thức gốc.

Tuy nhiên, nếu trong @Before chỉ dùng System.out.println() để in thông báo lỗi thì chương trình chỉ hiển thị cảnh báo ra màn hình, chứ không dừng luồng xử lý.

Vì vậy, sau khi in log xong, phương thức gốc như addProduct() vẫn tiếp tục được thực thi bình thường.

Muốn chặn phương thức gốc chạy tiếp, cần ném ra ngoại lệ như RuntimeException hoặc AccessDeniedException. Khi exception được ném ra trong @Before Advice, luồng chương trình sẽ bị ngắt ngay lập tức và phương thức addProduct() sẽ không được gọi.