package ra.edu.bai1_session19;

public class TokenService {
    private final String SECRET_KEY = "superSecretKey";
    private final long ACCESS_TOKEN_EXPIRATION_MS = TimeUnit.MINUTES.toMillis(15); // 15 phút

    public String generateAccessToken(String username) {
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + ACCESS_TOKEN_EXPIRATION_MS);
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(now)
                .setExpiration(expiryDate)
                .signWith(SignatureAlgorithm.HS256, SECRET_KEY)
                .compact();
    }

    public boolean validateToken(String token) {
        try {
            Jwts.parser().setSigningKey(SECRET_KEY).parseClaimsJws(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public long getExpirationTimeMs() {
        return ACCESS_TOKEN_EXPIRATION_MS;
    }

    public static void main(String[] args) {
        TokenService tokenService = new TokenService();

        System.out.println("=== KIỂM TRA ACCESS TOKEN ===");
        System.out.println("Thời hạn token: " + tokenService.getExpirationTimeMs() + " ms");
        System.out.println("Thời hạn token: " + TimeUnit.MILLISECONDS.toMinutes(tokenService.getExpirationTimeMs()) + " phút");

        String username = "test_user";
        String token = tokenService.generateAccessToken(username);
        System.out.println("\nToken đã được tạo cho user: " + username);
        System.out.println("Token: " + token);

        var claims = Jwts.parser()
                .setSigningKey(tokenService.SECRET_KEY)
                .parseClaimsJws(token)
                .getBody();

        Date issuedAt = claims.getIssuedAt();
        Date expiration = claims.getExpiration();

        long actualLifetime = expiration.getTime() - issuedAt.getTime();

        System.out.println("\n=== THÔNG TIN TOKEN ===");
        System.out.println("Thời điểm tạo: " + issuedAt);
        System.out.println("Thời điểm hết hạn: " + expiration);
        System.out.println("Thời gian sống thực tế: " + actualLifetime + " ms");
        System.out.println("Thời gian sống thực tế: " + TimeUnit.MILLISECONDS.toMinutes(actualLifetime) + " phút");

        // Test 4: Kiểm tra token còn hiệu lực
        boolean isValid = tokenService.validateToken(token);
        System.out.println("\nToken còn hiệu lực: " + isValid);
    }
}
