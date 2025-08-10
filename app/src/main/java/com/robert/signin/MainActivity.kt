package com.robert.signin

import android.os.Bundle
import android.view.View
import android.view.ViewTreeObserver
import android.widget.Toast
import android.window.SplashScreen
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.core.widget.addTextChangedListener
import com.robert.signin.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)

        var database : List<Data> =mutableListOf(
            Data("robertromany001@gmail.com", "Robert0000"),
            Data("ahmed123@gmail.com", "AhmedPass123"),
            Data("sara.test@yahoo.com", "Sara_4567"),
            Data("mohamed.dev@hotmail.com", "Moha@1234"),
            Data("lina.user@gmail.com", "LinaSecure01"),
            Data("test.account@gmail.com", "TestPass!999")
        )
        binding.tfEmail.addTextChangedListener{
            binding.tfEmailLayout.isErrorEnabled = false
        }

        binding.tfPassword.addTextChangedListener {
            binding.tfPasswordLayout.isErrorEnabled = false
        }



        binding.btnLogin.setOnClickListener {
            val emailText = binding.tfEmail.text.toString()
            val passwordText = binding.tfPassword.text.toString()
            val user = database.find { it.email == emailText.trim() }

            if(user !=null){
                if(user.password==passwordText.trim()){
                    Toast.makeText(this,"welcome Back", Toast.LENGTH_SHORT).show()
                }else{
                    binding.tfPasswordLayout.errorIconDrawable=null
                    binding.tfPasswordLayout.isErrorEnabled=true
                    binding.tfPasswordLayout.error="Wrong Password"

                }

            } else{
                binding.tfEmailLayout.errorIconDrawable=null
                binding.tfEmailLayout.isErrorEnabled=true
                binding.tfEmailLayout.error="Email is not Exist"
            }

            if(emailText.trim().isEmpty()){
                binding.tfEmailLayout.errorIconDrawable=null
                binding.tfEmailLayout.isErrorEnabled=true
                binding.tfEmailLayout.error ="*Required"
            }
            if(passwordText.trim().isEmpty()) {
                binding.tfPasswordLayout.errorIconDrawable = null
                binding.tfPasswordLayout.isErrorEnabled = true
                binding.tfPasswordLayout.error = "*Required"
            }

        }
            binding.btnGoogle.setOnClickListener {
                Toast.makeText(this,"Google", Toast.LENGTH_SHORT).show()
            }
            binding.btnFacebook.setOnClickListener {
                Toast.makeText(this,"Facebook", Toast.LENGTH_SHORT).show()
            }
            binding.btnX.setOnClickListener {
                Toast.makeText(this,"X", Toast.LENGTH_SHORT).show()
            }



    }

}
