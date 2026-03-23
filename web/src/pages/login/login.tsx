import Taro from '@tarojs/taro'
import { View, Text, Input, Button } from '@tarojs/components'
import { useState } from 'react'
import { useRouter } from '@tarojs/taro'
import './login.scss'

export default function Login() {
  // const router = useRouter()
  const [phone, setPhone] = useState('')
  const [password, setPassword] = useState('')
  const [remember, setRemember] = useState(false)

  const handleLogin = () => {
    if (!phone || !password) {
      return
    }
    
    Taro.navigateTo({ url: '/pages/index/index' })
    // router.redirarect({ url: '/pages/index/index' })
  }

  return (
    <View className="login-page">
      <View className="login-bg"></View>
      
      <View className="login-content">
        <View className="logo-section">
          <View className="logo-icon">T</View>
          <Text className="logo-title">欢迎回来</Text>
          <Text className="logo-subtitle">请登录您的账号</Text>
        </View>

        <View className="form-section">
          <View className="form-item">
            <Text className="form-label">手机号</Text>
            <Input
              className="form-input"
              type="text"
              placeholder="请输入手机号"
              value={phone}
              onInput={(e) => setPhone(e.detail.value)}
              maxlength={11}
            />
          </View>

          <View className="form-item">
            <Text className="form-label">密码</Text>
            <Input
              className="form-input"
              password={true}
              placeholder="请输入密码"
              value={password}
              onInput={(e) => setPassword(e.detail.value)}
              maxlength={20}
            />
          </View>

          <View className="form-options">
            <View className="remember-option" onClick={() => setRemember(!remember)}>
              <View className={`checkbox ${remember ? 'checked' : ''}`}>
                {remember && <Text className="check-mark">✓</Text>}
              </View>
              <Text className="remember-text">记住我</Text>
            </View>
            <Text className="forgot-text">忘记密码？</Text>
          </View>

          <Button className="login-btn" onClick={handleLogin}>
            登 录
          </Button>

          <View className="divider-line">
            <View className="divider-left"></View>
            <Text className="divider-text">或</Text>
            <View className="divider-right"></View>
          </View>

          <View className="social-section">
            <View className="social-btn">
              <Text className="social-icon">🍎</Text>
            </View>
            <View className="social-btn">
              <Text className="social-icon">📱</Text>
            </View>
          </View>
        </View>

        <View className="footer-section">
          <Text className="footer-text">还没有账号？</Text>
          <Text className="footer-link">立即注册</Text>
        </View>
      </View>

      <View className="footer-decor">
        <Text className="footer-decor-text">登录即表示同意我们的服务条款和隐私政策</Text>
      </View>
    </View>
  )
}
