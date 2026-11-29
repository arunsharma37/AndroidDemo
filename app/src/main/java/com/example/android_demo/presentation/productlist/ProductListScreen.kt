package com.example.android_demo.presentation.productlist

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.android_demo.presentation.productlist.ProductUiState.Error

@Composable
fun ProductListScreen(
    viewModel: ProductViewModel= hiltViewModel()
) {

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    when(val state =uiState){

        ProductUiState.Loading ->{

            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ){

                CircularProgressIndicator()
            }
        }

        is ProductUiState.Success ->{

            LazyColumn(modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                items(
                    items=state.producta,
                    key= {it.id}
                ){

                        Card(modifier= Modifier.fillMaxWidth()) {

                            Column(
                                modifier=Modifier.padding(16.dp)
                            ){
                                Text(text = it.title,
                                    style = MaterialTheme.typography.titleLarge)
                                Text(it.description)

                                Text(
                                    text= "Price: ${it.price}"
                                )
                            }
                        }
                }

            }
        }

        is ProductUiState.Error ->{
            Column(modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center) {

                Text(state.message)

                Button(
                    onClick = {
                        viewModel.fetchProducts()
                    }
                ) {

                    Text("Retry")
                }
            }

        }
    }
}