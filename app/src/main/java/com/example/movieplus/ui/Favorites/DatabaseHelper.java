// Modify your table creation to only store necessary fields
@Override
public void onCreate(SQLiteDatabase db) {
    String CREATE_FAVORITES_TABLE = "CREATE TABLE " + TABLE_FAVORITES + "("
            + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + COLUMN_NAME + " TEXT,"
            + COLUMN_IMAGE_URL + " TEXT"
            + ")";
    db.execSQL(CREATE_FAVORITES_TABLE);
}

// Update your addFavorite method
public void addFavorite(Movie movie) {
    SQLiteDatabase db = this.getWritableDatabase();
    ContentValues values = new ContentValues();
    values.put(COLUMN_NAME, movie.getName());
    values.put(COLUMN_IMAGE_URL, movie.getImageUrl());
    db.insert(TABLE_FAVORITES, null, values);
    db.close();
}

// Update your getAllFavorites method
public List<Movie> getAllFavorites() {
    List<Movie> favorites = new ArrayList<>();
    SQLiteDatabase db = this.getReadableDatabase();
    Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_FAVORITES, null);

    if (cursor.moveToFirst()) {
        do {
            Movie movie = new Movie(
                    cursor.getString(1), // name
                    cursor.getString(2)  // imageUrl
            );
            favorites.add(movie);
        } while (cursor.moveToNext());
    }
    cursor.close();
    return favorites;
}