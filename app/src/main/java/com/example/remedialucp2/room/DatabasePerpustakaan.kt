import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.perpustakaan.room.BukuDao
import com.example.perpustakaan.room.KategoriDao
import com.example.remedialucp2.room.BukuFisik
import com.example.remedialucp2.room.BukuPengarang
import com.example.remedialucp2.room.JudulBuku
import com.example.remedialucp2.room.JudulBukuDao
import com.example.remedialucp2.room.Kategori
import com.example.remedialucp2.room.Pengarang
import com.example.remedialucp2.room.PengarangDao


@Database(
    entities = [
        JudulBuku::class,
        BukuFisik::class,
        Kategori::class,
        Pengarang::class,
        BukuPengarang::class
    ],
    version = 1,
    exportSchema = false
)
abstract class DatabasePerpustakaan : RoomDatabase() {


    abstract fun bukuDao(): BukuDao
    abstract fun judulBukuDao(): JudulBukuDao
    abstract fun pengarangDao(): PengarangDao
    abstract fun kategoriDao(): KategoriDao

    companion object {

        @Volatile
        private var INSTANCE: DatabasePerpustakaan? = null

        fun getDatabase(context: Context): DatabasePerpustakaan =
            INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    DatabasePerpustakaan::class.java,
                    "perpustakaan_db"
                )
                    // sementara aman untuk development
                    .fallbackToDestructiveMigration()
                    .build()
                    .also { INSTANCE = it }
            }
    }
}