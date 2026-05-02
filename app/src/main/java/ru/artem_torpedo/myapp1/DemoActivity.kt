package ru.artem_torpedo.myapp1

import android.content.Intent
import android.os.Bundle
import android.os.Parcel
import android.os.Parcelable
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.os.bundleOf
import kotlinx.parcelize.Parcelize
import ru.artem_torpedo.myapp1.databinding.ActivityDemoBinding
import java.io.Serializable

class DemoActivity : AppCompatActivity() {
    private var _binding: ActivityDemoBinding? = null
    private val binding
        get() = _binding ?: throw Exception("binding equals null")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityDemoBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)

        val word = DemoWord("Headset", "Наушники")
        val word2 = DemoParcelableWord("Mouse", "Мышка")
        val word3 = ParcelableAnnotationWord("Keyboard", "Клавиатура")

        binding.btnKidsActivity.setOnClickListener {
            val intent = Intent(this@DemoActivity, DemoActivity2::class.java)
//            intent.putExtra("Super_secret1", "Stringing")
//            intent.putExtra("Super_secret2", (1..10).random())
//            intent.putExtra("Super_secret3", word)
//            intent.putExtra("Super_secret4", word2)
//            intent.putExtra("Super_secret5", word3)

            intent.putExtras(
                bundleOf(
                    "Super_secret1" to "Stringing",
                    "Super_secret2" to (1..10).random(),
                    "Super_secret3" to word,
                    "Super_secret4" to word2,
                    "Super_secret5" to word3,
                )
            )
            startActivity(intent)
        }
    }

    data class DemoWord(
        val original: String,
        val translate: String,
        var learned: Boolean = false,
    ) : Serializable {
        override fun toString(): String {
            return original
        }
    }

    data class DemoParcelableWord(
        val original: String,
        val translate: String,
        var learned: Boolean = false,
    ) : Parcelable {
        override fun describeContents(): Int = 0

        override fun writeToParcel(p0: Parcel, p1: Int) {
            p0.writeString(original)
            p0.writeString(translate)
            p0.writeByte(if (learned) 1 else 0)
        }

        constructor(parcel: Parcel) : this(
            parcel.readString().toString(),
            parcel.readString().toString(),
            parcel.readByte() == 1.toByte()
        )

        companion object CREATOR : Parcelable.Creator<DemoParcelableWord> {
            override fun createFromParcel(p0: Parcel?): DemoParcelableWord? {
                return DemoParcelableWord(p0 as Parcel)
            }

            override fun newArray(size: Int): Array<out DemoParcelableWord?>? {
                return arrayOfNulls(size)
            }

        }
    }

    @Parcelize
    data class ParcelableAnnotationWord(
        val original: String,
        val translate: String,
        var learned: Boolean = false,
    ) : Parcelable
}