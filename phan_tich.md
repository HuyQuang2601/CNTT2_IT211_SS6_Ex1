# Phân tích bài toán đo hiệu năng

Việc chèn thủ công logic đo thời gian bằng System.currentTimeMillis()
vào từng phương thức vi phạm nguyên tắc Separation of Concerns (SoC)
- Phân tách trách nhiệm.

Lý do:

- TransactionService chỉ nên chịu trách nhiệm xử lý nghiệp vụ giao dịch.
- Logic đo hiệu năng là chức năng phụ (cross-cutting concern),
  không thuộc nghiệp vụ chính.

Hậu quả của việc chèn thủ công:
- Code bị lặp lại (Code Duplication)
- Khó bảo trì
- Gây Code Tangling (trộn lẫn nghiệp vụ và logging)
- Khi cần thay đổi cách logging phải sửa nhiều nơi

Giải pháp:
Sử dụng Spring AOP với @Around Advice để tách riêng logic đo hiệu năng
ra khỏi business logic.