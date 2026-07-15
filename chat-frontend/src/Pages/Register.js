import React, { useState } from "react";


export default function Register({ goToLogin }) {


    const [username,setUsername] = useState("");
    const [password,setPassword] = useState("");



    const register = async()=>{


        try{


            const response =
            await fetch(
                "http://localhost:8080/auth/register",
                {
                    method:"POST",

                    headers:{
                        "Content-Type":"application/json"
                    },


                    body:JSON.stringify({

                        username,
                        password

                    })

                }
            );



            const result =
            await response.text();



            console.log(
                "REGISTER RESPONSE =",
                result
            );



            alert(result);



            if(response.ok){

                goToLogin();

            }



        }
        catch(error){


            console.log(
                "Register error",
                error
            );


        }


    };




    return (

        <div style={styles.container}>


            <div style={styles.card}>


                <h2>
                    📝 Register
                </h2>



                <input

                style={styles.input}

                placeholder="Username"

                value={username}

                onChange={
                    e=>setUsername(e.target.value)
                }

                />



                <input

                style={styles.input}

                type="password"

                placeholder="Password"

                value={password}

                onChange={
                    e=>setPassword(e.target.value)
                }

                />



                <button

                style={styles.button}

                onClick={register}

                >

                    Register

                </button>



                <p>

                    Already have account?

                    <span

                    style={styles.link}

                    onClick={goToLogin}

                    >

                    Login

                    </span>

                </p>



            </div>


        </div>

    );


}





const styles={


container:{

height:"100vh",

display:"flex",

justifyContent:"center",

alignItems:"center",

background:"#f4f6f8"

},



card:{


width:"320px",

padding:"30px",

background:"#fff",

borderRadius:"10px",

boxShadow:"0 4px 10px rgba(0,0,0,0.1)",

textAlign:"center"


},



input:{


width:"100%",

padding:"10px",

marginBottom:"15px",

boxSizing:"border-box",

borderRadius:"5px",

border:"1px solid #ccc"


},



button:{


width:"100%",

padding:"10px",

background:"#007bff",

color:"white",

border:"none",

borderRadius:"5px",

cursor:"pointer"


},



link:{


color:"blue",

cursor:"pointer",

marginLeft:"5px"


}


};