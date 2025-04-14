import React from 'react'
import { useNavigate } from 'react-router-dom'
import backgroundImg from '../assets/Background_Whiteboard.jpg' // adjust path if needed
import './welcome.css'

const Welcome = () => {
  const navigate = useNavigate()

  return (
    <div
      className="welcome-container"
      style={{ backgroundImage: `url(${backgroundImg})` }}
    >
      <h1>Welcome to CanvasConnect!</h1>
      <p>
        Your creative space, now online. CanvasConnect is an intuitive and powerful whiteboard application designed to bring your ideas to life. Whether you're collaborating with a team, sketching a new concept, or just brainstorming, our platform offers a seamless experience.
      </p>
      <div className="buttons">
        <button onClick={() => navigate('/app')}>Login</button>
        <button onClick={() => alert('Signup will be available soon!')}>Signup</button>
      </div>
    </div>
  )
}

export default Welcome
