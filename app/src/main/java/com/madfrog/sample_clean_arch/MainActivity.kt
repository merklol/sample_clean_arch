package com.madfrog.sample_clean_arch

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.madfrog.sample_clean_arch.application.events.SimpleEventDispatcher
import com.madfrog.sample_clean_arch.application.order.AnalyticsEventHandler
import com.madfrog.sample_clean_arch.application.order.OrderApplicationService
import com.madfrog.sample_clean_arch.infrastructure.OrderRepositoryImpl
import com.madfrog.sample_clean_arch.ui.order.OrderScreen
import com.madfrog.sample_clean_arch.ui.order.OrderViewModel
import com.madfrog.sample_clean_arch.ui.theme.Sample_clean_archTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Sample_clean_archTheme {
                val orderViewModel: OrderViewModel = viewModel(
                    factory = viewModelFactory {
                        initializer {
                            OrderViewModel(
                                orderService = OrderApplicationService(
                                    orderRepository = OrderRepositoryImpl(),
                                    eventDispatcher = SimpleEventDispatcher(
                                        listOf(
                                            AnalyticsEventHandler()
                                        )
                                    )
                                )
                            )
                        }
                    }
                )
                OrderScreen(orderViewModel)
            }
        }
    }
}