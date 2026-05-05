1. Xác định Input/Output

Input: Tham số withdrawAmount nhận từ client (Nên sử dụng kiểu Long hoặc BigDecimal để tránh sai số dấu phẩy động trong tài chính).

Output:

Hợp lệ (true): Cho phép đi tiếp vào Controller để gọi Service thực hiện rút tiền.

Không hợp lệ (false): Đẩy ra thông báo lỗi (Ví dụ: "Số tiền rút phải là bội số của 10.000 VNĐ") và chặn đứng request ngay tại cửa ngõ.

2. Đề xuất phương án thiết kế
   Thay vì nhồi nhét toàn bộ logic vào một Custom Annotation duy nhất, thiết kế chuẩn Clean Code (cụ thể là Single Responsibility Principle - SRP) khuyến khích chúng ta chia để trị:

Bẫy dữ liệu null: Giao cho @NotNull mặc định của Spring.

Bẫy dữ liệu < 50.000 (hoặc số âm): Giao cho @Min(50000) mặc định của Spring.

Logic nghiệp vụ đặc thù (Bội số của 10.000): Xây dựng Custom Annotation @MultipleOfTenThousand.

3. Mã giả logic bên trong Validator (Pseudocode)
   Theo Best Practice của Bean Validation, một Custom Validator luôn phải trả về true nếu giá trị đầu vào là null. Việc bắt lỗi null là trách nhiệm của @NotNull. Điều này giúp tránh việc ném ra 2 thông báo lỗi cùng một lúc khi khách hàng truyền null.
4. Hàm isValid(withdrawAmount):
   // 1. Xử lý bẫy null
   NẾU withdrawAmount BẰNG null:
   TRẢ VỀ true (Bỏ qua để @NotNull lo)

   // 2. Kiểm tra nghiệp vụ
   NẾU withdrawAmount CHIA LẤY DƯ cho 10000 KHÁC 0:
   TRẢ VỀ false (Báo lỗi không hợp lệ)

   // 3. Vượt qua mọi rào cản
   TRẢ VỀ true