2. Vì sao xảy ra lỗi vượt số lượng?

Race condition:

10 request cùng lúc
↓
cùng đọc quantity = 1
↓
cùng trừ xuống 0
↓
=> 10 người đều dùng được 
3. Giải pháp chọn
✔ Chọn: PESSIMISTIC LOCK
@Lock(LockModeType.PESSIMISTIC_WRITE)
Lý do:
Flash sale → cạnh tranh cực cao
Cần khóa DB ngay
Đảm bảo chỉ 1 thread xử lý