public void findUser(String username) {
    if (username == null || username.trim().isEmpty()) {
        throw new IllegalArgumentException("Username cannot be null or empty");
    }

    String sql = "SELECT id, name FROM users WHERE name = ?";

    try (Connection conn = DriverManager.getConnection(dbUrl, dbUser, dbPassword);
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, username);
        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                long id = rs.getLong("id");
                String name = rs.getString("name");
                // future mapping
            }
        }

    } catch (SQLException e) {
        throw new DatabaseAccessException("Failed to find user: " + username, e);
    }
}
