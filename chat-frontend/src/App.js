import React, { useState } from "react";

import Login from "./Pages/login";
import Register from "./Pages/Register";
import Chat from "./Components/Chat";



function App(){
console.log("LOGIN =", Login);
console.log("REGISTER =", Register);
console.log("CHAT =", Chat);

const [user,setUser]=useState(
    localStorage.getItem("username")
);


const [showRegister,setShowRegister]=useState(false);




const handleLogin=(username,token)=>{


    localStorage.setItem(
        "username",
        username
    );


    localStorage.setItem(
        "token",
        token
    );


    setUser(username);

};




const logout=()=>{


    localStorage.clear();

    setUser(null);

};





return (

<div>


{
!user ?


(

showRegister ?

<Register 
    goToLogin={
        ()=>setShowRegister(false)
    }
/>


:

<Login 
    onLogin={handleLogin}
    goToRegister={
        ()=>setShowRegister(true)
    }
/>


)


:

<Chat

username={user}

/>


}



</div>

);


}


export default App;