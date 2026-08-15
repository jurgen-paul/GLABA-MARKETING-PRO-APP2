package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.TransactionEntity
import com.example.data.TransactionRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

enum class AppLanguage(val displayName: String, val flagUrl: String) {
    ENGLISH("English", "https://flagcdn.com/w20/us.png"),
    ESPANOL("Español", "https://flagcdn.com/w20/es.png"),
    FRANCAIS("Français", "https://flagcdn.com/w20/fr.png"),
    DEUTSCH("Deutsch", "https://flagcdn.com/w20/de.png"),
    CHINESE("中文", "https://flagcdn.com/w20/cn.png")
}

data class CurrencyInfo(
    val code: String,
    val symbol: String,
    val exchangeRate: Double,
    val flagUrl: String,
    val defaultCountry: String
)

class GlobalMarketViewModel(private val repository: TransactionRepository) : ViewModel() {

    // Localization Translations
    private val translations = mapOf(
        AppLanguage.ENGLISH to mapOf(
            "app_title" to "GlobalMarket Pro",
            "hero_title" to "Sell Globally, Accept Payments Locally",
            "hero_desc" to "Reach customers worldwide with localized payment options and marketing automation.",
            "terminal_title" to "Global Payment Terminal",
            "amount" to "Amount (USD)",
            "currency" to "Target Currency",
            "pay_now" to "Pay Now",
            "checkout_title" to "Complete Payment",
            "card_number" to "Card Number",
            "expiry" to "Expiry Date",
            "cvv" to "CVV",
            "card_holder" to "Name on Card",
            "country" to "Country",
            "pay_button" to "Pay",
            "secure_payment" to "Secure payment encrypted",
            "active_sub" to "Active Subscription",
            "renew_date" to "Next Renewal",
            "org_id" to "Organization ID",
            "analytics_title" to "Global Sales Distribution",
            "sub_success" to "Payment Successful!",
            "sub_created" to "Subscription created successfully.",
            "history_title" to "Transaction History",
            "no_transactions" to "No transactions found yet.",
            "start_trial" to "Start Free Trial",
            "watch_demo" to "Watch Demo",
            "processing" to "Processing secure transaction..."
        ),
        AppLanguage.ESPANOL to mapOf(
            "app_title" to "GlobalMarket Pro",
            "hero_title" to "Venda globalmente, acepte pagos localmente",
            "hero_desc" to "Llegue a clientes de todo el mundo con opciones de pago localizadas y automatización de marketing.",
            "terminal_title" to "Terminal de Pago Global",
            "amount" to "Cantidad (USD)",
            "currency" to "Moneda de Destino",
            "pay_now" to "Pagar Ahora",
            "checkout_title" to "Completar Pago",
            "card_number" to "Número de Tarjeta",
            "expiry" to "Fecha de Vencimiento",
            "cvv" to "CVV",
            "card_holder" to "Nombre en la Tarjeta",
            "country" to "País",
            "pay_button" to "Pagar",
            "secure_payment" to "Pago seguro encriptado",
            "active_sub" to "Suscripción Activa",
            "renew_date" to "Próxima Renovación",
            "org_id" to "ID de la Organización",
            "analytics_title" to "Distribución de Ventas Globales",
            "sub_success" to "¡Pago Exitoso!",
            "sub_created" to "Suscripción creada correctamente.",
            "history_title" to "Historial de Transacciones",
            "no_transactions" to "Aún no hay transacciones.",
            "start_trial" to "Iniciar Prueba Gratis",
            "watch_demo" to "Ver Demo",
            "processing" to "Procesando transacción segura..."
        ),
        AppLanguage.FRANCAIS to mapOf(
            "app_title" to "GlobalMarket Pro",
            "hero_title" to "Vendez globalement, acceptez localement",
            "hero_desc" to "Touchez des clients du monde entier avec des options de paiement localisées et l'automatisation du marketing.",
            "terminal_title" to "Terminal de Paiement Global",
            "amount" to "Montant (USD)",
            "currency" to "Devise Cible",
            "pay_now" to "Payer Maintenant",
            "checkout_title" to "Finaliser le Paiement",
            "card_number" to "Numéro de Carte",
            "expiry" to "Date d'Expiration",
            "cvv" to "CVV",
            "card_holder" to "Nom sur la Carte",
            "country" to "Pays",
            "pay_button" to "Payer",
            "secure_payment" to "Paiement sécurisé crypté",
            "active_sub" to "Abonnement Actif",
            "renew_date" to "Prochain Renouvellement",
            "org_id" to "ID de l'Organisation",
            "analytics_title" to "Distribution des Ventes",
            "sub_success" to "Paiement Réussi!",
            "sub_created" to "Abonnement créé avec succès.",
            "history_title" to "Historique des Transactions",
            "no_transactions" to "Aucune transaction pour le moment.",
            "start_trial" to "Essai Gratuit",
            "watch_demo" to "Voir la Démo",
            "processing" to "Traitement de la transaction sécurisée..."
        ),
        AppLanguage.DEUTSCH to mapOf(
            "app_title" to "GlobalMarket Pro",
            "hero_title" to "Global verkaufen, lokal kassieren",
            "hero_desc" to "Erreichen Sie Kunden weltweit mit lokalisierten Zahlungsoptionen und Marketingautomatisierung.",
            "terminal_title" to "Globales Zahlungsterminal",
            "amount" to "Betrag (USD)",
            "currency" to "Zielwährung",
            "pay_now" to "Jetzt Bezahlen",
            "checkout_title" to "Zahlung Abschließen",
            "card_number" to "Kartennummer",
            "expiry" to "Ablaufdatum",
            "cvv" to "CVV",
            "card_holder" to "Name auf der Karte",
            "country" to "Land",
            "pay_button" to "Bezahlen",
            "secure_payment" to "Sichere verschlüsselte Zahlung",
            "active_sub" to "Aktives Abonnement",
            "renew_date" to "Nächste Verlängerung",
            "org_id" to "Organisations-ID",
            "analytics_title" to "Globale Verkaufsverteilung",
            "sub_success" to "Zahlung Erfolgreich!",
            "sub_created" to "Abonnement erfolgreich erstellt.",
            "history_title" to "Transaktionsverlauf",
            "no_transactions" to "Noch keine Transaktionen vorhanden.",
            "start_trial" to "Kostenlose Testversion",
            "watch_demo" to "Demo Anschauen",
            "processing" to "Sichere Transaktion wird verarbeitet..."
        ),
        AppLanguage.CHINESE to mapOf(
            "app_title" to "GlobalMarket Pro",
            "hero_title" to "全球销售，本地收款",
            "hero_desc" to "利用本地化支付方案和营销自动化，触达全球每一位客户。",
            "terminal_title" to "全球支付终端",
            "amount" to "金额 (美元)",
            "currency" to "目标货币",
            "pay_now" to "立即支付",
            "checkout_title" to "完成支付",
            "card_number" to "卡号",
            "expiry" to "有效期",
            "cvv" to "安全码",
            "card_holder" to "持卡人姓名",
            "country" to "国家/地区",
            "pay_button" to "支付",
            "secure_payment" to "安全加密支付",
            "active_sub" to "生效中订阅",
            "renew_date" to "下期扣款日",
            "org_id" to "机构识别码",
            "analytics_title" to "全球销售分布图",
            "sub_success" to "支付成功！",
            "sub_created" to "您的全球商业订阅已成功激活。",
            "history_title" to "交易历史纪录",
            "no_transactions" to "暂无历史交易流水。",
            "start_trial" to "开始免费体验",
            "watch_demo" to "观看演示视频",
            "processing" to "正在进行安全金融级交易处理..."
        )
    )

    val currencies = listOf(
        CurrencyInfo("USD", "$", 1.0, "https://flagcdn.com/w20/us.png", "United States"),
        CurrencyInfo("EUR", "€", 0.92, "https://flagcdn.com/w20/eu.png", "Germany"),
        CurrencyInfo("GBP", "£", 0.78, "https://flagcdn.com/w20/gb.png", "United Kingdom"),
        CurrencyInfo("JPY", "¥", 155.20, "https://flagcdn.com/w20/jp.png", "Japan"),
        CurrencyInfo("CNY", "¥", 7.25, "https://flagcdn.com/w20/cn.png", "China")
    )

    // UI States
    private val _selectedLanguage = MutableStateFlow(AppLanguage.ENGLISH)
    val selectedLanguage = _selectedLanguage.asStateFlow()

    private val _selectedCurrency = MutableStateFlow(currencies[1]) // Default target: EUR
    val selectedCurrency = _selectedCurrency.asStateFlow()

    private val _amountUsd = MutableStateFlow("49.99")
    val amountUsd = _amountUsd.asStateFlow()

    private val _isCheckoutVisible = MutableStateFlow(false)
    val isCheckoutVisible = _isCheckoutVisible.asStateFlow()

    private val _isProcessing = MutableStateFlow(false)
    val isProcessing = _isProcessing.asStateFlow()

    private val _paymentSuccess = MutableStateFlow(false)
    val paymentSuccess = _paymentSuccess.asStateFlow()

    private val _isSubscribed = MutableStateFlow(false)
    val isSubscribed = _isSubscribed.asStateFlow()

    // Form inputs
    val cardHolderName = MutableStateFlow("")
    val cardNumber = MutableStateFlow("")
    val expiryDate = MutableStateFlow("")
    val cvv = MutableStateFlow("")
    val selectedCountry = MutableStateFlow("United States")

    // Database source
    val transactions: StateFlow<List<TransactionEntity>> = repository.allTransactions
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun translate(key: String): String {
        return translations[_selectedLanguage.value]?.get(key) ?: key
    }

    fun selectLanguage(language: AppLanguage) {
        _selectedLanguage.value = language
    }

    fun selectCurrency(currency: CurrencyInfo) {
        _selectedCurrency.value = currency
        selectedCountry.value = currency.defaultCountry
    }

    fun updateAmountUsd(amount: String) {
        // Allow only valid numeric inputs
        if (amount.isEmpty() || amount.toDoubleOrNull() != null || amount.endsWith(".")) {
            _amountUsd.value = amount
        }
    }

    fun openCheckout() {
        _isCheckoutVisible.value = true
        _paymentSuccess.value = false
        _isProcessing.value = false
    }

    fun closeCheckout() {
        _isCheckoutVisible.value = false
    }

    fun performSimulatedPayment() {
        val rawAmount = _amountUsd.value.toDoubleOrNull() ?: 49.99
        val targetCurr = _selectedCurrency.value
        val converted = rawAmount * targetCurr.exchangeRate

        viewModelScope.launch {
            _isProcessing.value = true
            delay(2000) // Simulated processing latency
            _isProcessing.value = false
            _paymentSuccess.value = true
            _isSubscribed.value = true

            // Save transaction to local Room database
            val transaction = TransactionEntity(
                amountInUsd = rawAmount,
                targetCurrency = targetCurr.code,
                convertedAmount = converted,
                customerName = if (cardHolderName.value.isBlank()) "John Doe" else cardHolderName.value,
                country = selectedCountry.value,
                stripeSubscriptionId = "sub_" + (100000..999999).random() + "org_6RsNhnGbSQ3s7rFPAoYfQjA"
            )
            repository.insert(transaction)

            delay(2000) // Keep success showing briefly before closing
            _isCheckoutVisible.value = false
            _paymentSuccess.value = false
        }
    }

    fun clearHistory() {
        viewModelScope.launch {
            repository.clearAll()
            _isSubscribed.value = false
        }
    }
}

class GlobalMarketViewModelFactory(private val repository: TransactionRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(GlobalMarketViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return GlobalMarketViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
