import { createApp } from 'vue'
import App from './App.vue'
import router from './router'
import './assets/global.css'
import usePoints from '@/composables/chekPoints'
import { authToken, isAuthenticated } from '@/composables/flagAuth'

const pointsStore = usePoints()

const app = createApp(App)
app.use(router)

app.provide('pointsStore', pointsStore)
app.provide('authToken', authToken)
app.provide('isAuthenticated', isAuthenticated)

app.mount('#app')
