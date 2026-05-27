Phần 1 – Phân tích logic
Nguyên nhân gốc rễ khiến frontend nhận về chuỗi ký tự lạ [Movie@3a1b2c3d, ...] thay vì JSON nằm ở hai điểm sau:

1. Ép kiểu về String thủ công bằng toString()
   Trong phương thức getMovies(), bạn đang để kiểu trả về là String và sử dụng lệnh:

Java
return movies.toString();
Khi bạn gọi toString() trên một List, Java sẽ duyệt qua từng phần tử và gọi hàm toString() của phần tử đó.
Vì class Movie của bạn chưa override (viết đè) hàm toString(), nên nó sẽ dùng hàm toString() mặc định của lớp Object. 
Hàm này trả về chuỗi theo định dạng: TenClass@MaHashCode (ví dụ: Movie@3a1b2c3d). Đây hoàn toàn là text thuần túy chứ 
không phải định dạng JSON.

2. "Tước đi" sức mạnh tự động hóa của Spring Boot
   Bản chất khi bạn dùng annotation @RestController, Spring Boot đã tích hợp sẵn thư viện Jackson. Thư viện này có 
   nhiệm vụ tự động chuyển đổi (serialize) các Object hoặc List trong Java thành chuỗi JSON một cách hoàn hảo.
   Tuy nhiên, vì bạn cấu hình kiểu trả về là String, Spring Boot hiểu rằng bạn muốn trả về một chuỗi văn bản thô, nên nó
   không kích hoạt bộ chuyển đổi Jackson nữa.