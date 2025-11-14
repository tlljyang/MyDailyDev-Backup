class MainActivity : AppCompatActivity() {
    @Override
    protected fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }

    fun Welcome(view: View?) {
        Toast.makeText(this, "欢迎来到安卓世界", Toast.LENGTH_SHORT).show()
    }
}