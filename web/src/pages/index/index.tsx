import { View, Text } from '@tarojs/components'
import { useLoad } from '@tarojs/taro'
import './index.css'

export default function Index () {
  useLoad(() => {
    console.log('Page loaded.')
  })

  return (
    <View className='flex items-center justify-center h-screen bg-gray-100'>
      <Text className="text-2xl font-bold text-blue-600">Hello world!</Text>
    </View>
  )
}
