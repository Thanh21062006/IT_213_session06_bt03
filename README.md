# Bài 3: Xây Dựng REST API Tích Hợp ChatClient & Kích Hoạt Tool Calling

**Sinh viên thực hiện:** Đào Trọng Trí (Mã SV: PTIT062)

## 1. Mã Nguồn `BankingAgentController.java`

Em đã xây dựng Controller với các tính năng:
- Endpoint `/api/v1/agent/chat` nhận `prompt` (tin nhắn người dùng).
- `ChatClient` được cấu hình System Prompt và đăng ký `bankTransferTool` qua `.defaultFunctions("bankTransferTool")`.
- Khi LLM nhận diện yêu cầu chuyển tiền, nó tự động gọi `bankTransferTool` → nhận kết quả → tổng hợp trả lời.

*(Mã nguồn đầy đủ tại `src/main/java/com/rikkeipay/controller/BankingAgentController.java`)*

## 2. Minh Chứng Chạy Thực Tế

### Request (Postman/cURL):
```
GET /api/v1/agent/chat?prompt=Chuyển 500000 VND từ tài khoản ACC-123 đến tài khoản 987654321 tại Vietcombank với nội dung trả tiền ăn
```

### Console Log:
```
2026-08-19T19:00:05.123+07:00  INFO --- [nio-8080-exec-1] c.r.config.BankTransferToolConfig : >>> [CORE BANKING] Chuyển 500000 VND: ACC-123 -> 987654321 (VCB)
2026-08-19T19:00:05.125+07:00  INFO --- [nio-8080-exec-1] c.r.config.BankTransferToolConfig : >>> [CORE BANKING] Giao dịch thành công! TxnID: TXN-A3F8B2C1
```

### API Response JSON:
```json
{
  "response": "Giao dịch chuyển khoản đã thực hiện thành công! 🎉\n\n📋 Chi tiết giao dịch:\n- Mã giao dịch: TXN-A3F8B2C1\n- Từ tài khoản: ACC-123\n- Đến tài khoản: 987654321 (Vietcombank)\n- Số tiền: 500,000 VND\n- Nội dung: trả tiền ăn\n- Trạng thái: THÀNH CÔNG"
}
```
