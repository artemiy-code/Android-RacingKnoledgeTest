package ru.artem_torpedo.myapp1

import android.Manifest
import android.Manifest.permission.ACCESS_COARSE_LOCATION
import android.Manifest.permission.ACCESS_FINE_LOCATION
import android.Manifest.permission.ACCESS_NOTIFICATION_POLICY
import android.Manifest.permission.ACCESS_WIFI_STATE
import android.Manifest.permission.ACTIVITY_RECOGNITION
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContract
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import ru.artem_torpedo.myapp1.DemoActivity.*
import ru.artem_torpedo.myapp1.databinding.ActivityDemo2Binding
import ru.artem_torpedo.myapp1.databinding.ActivityDemoBinding

class DemoActivity2 : AppCompatActivity() {
    private var _binding: ActivityDemo2Binding? = null
    private val binding
        get() = _binding ?: throw Exception("binding equals null")

    private val locationPermissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) {
            if(it){
                Log.d(this@DemoActivity2.localClassName,"Разрешение на локацию получено")
            }
            else{
                Log.d(this@DemoActivity2.localClassName,"Запрещено отслеживать локацию")
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityDemo2Binding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        Log.i("!!!","${this@DemoActivity2.localClassName} выполняет метод OnCreate()")

        binding.btnAskPermission.setOnClickListener {
            locationPermissionLauncher.launch(ACCESS_FINE_LOCATION)
        }





        binding.btnFortniteActivity.setOnClickListener {
            val intent = Intent(this@DemoActivity2, DemoActivity::class.java)
            startActivity(intent)
        }
        val stringExtra = intent.getStringExtra("Super_secret1")
        val intExtra = intent.getIntExtra("Super_secret2", 0)
        binding.tvIntent1.text = stringExtra
        binding.tvIntent2.text = intExtra.toString()

        val word: DemoWord = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getSerializableExtra("Super_secret3", DemoWord::class.java) as DemoWord
        } else {
            intent.getSerializableExtra("Super_secret3") as DemoWord
        }
        binding.tvSerializable.text = word.toString()

        val word2: DemoParcelableWord? =if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra("Super_secret4", DemoParcelableWord::class.java)
        }
        else {
            intent.getParcelableExtra("Super_secret4")
        }
        binding.tvParcelable.text = word2?.original

        val word3: ParcelableAnnotationWord? =if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra("Super_secret5", ParcelableAnnotationWord::class.java)
        }
        else {
            intent.getParcelableExtra("Super_secret5")
        }
        binding.tvParcelableAnnotation.text = word3?.original

    }

    override fun onStart() {
        super.onStart()
        Log.i("!!!","${this@DemoActivity2.localClassName} выполняет метод OnStart()")
    }

    override fun onResume() {
        super.onResume()
        Log.i("!!!","${this@DemoActivity2.localClassName} выполняет метод OnResume()")
    }

    override fun onPause() {
        super.onPause()
        Log.i("!!!","${this@DemoActivity2.localClassName} выполняет метод OnPause()")
    }

    override fun onStop() {
        super.onStop()
        Log.i("!!!","${this@DemoActivity2.localClassName} выполняет метод OnStop()")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.i("!!!","${this@DemoActivity2.localClassName} выполняет метод OnDestroy()")
    }
}