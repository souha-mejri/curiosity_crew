import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import com.example.forgot.R

class ForgotPasswordActivity : AppCompatActivity() {

    lateinit var emailEditText: EditText
    lateinit var resetPasswordButton: Button


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        emailEditText = findViewById(R.id.emailEditText)
        resetPasswordButton = findViewById(R.id.resetPasswordButton)


        resetPasswordButton.setOnClickListener {
            val email = emailEditText.text.toString()


        }
    }
}



