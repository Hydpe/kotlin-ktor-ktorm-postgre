
package com.example.service

import com.example.model.User
import com.example.repo.UserRepo
class service(private val userRepo: UserRepo) {
    fun getAll(): List<User>
    {
        return userRepo.getAllUsers()
    }
    fun get(id: Int): User?
    {
        return userRepo.getUserById(id)
    }
    fun insert(user: User)
    {
        var check:Boolean = utility.checkEmail(user.email)
        if(check)
        {
            return userRepo.insertUser(user)
        }
        else
            println("Invalid email please try again")
    }
    fun update(user: User)
    {
        println("update triggered for user ${user.id}")
        var Check = utility.checkEmail(user.email)
        if (Check)
        {
            return userRepo.updateUser(user)
        }
        else {
            println("Not found gmail.com please enter valid email")
        }
    }
    fun delete(id: Int?)
    {
        return userRepo.deleteUserById(id)
    }
    fun updatebyname(user: User)
    {
        var Check = utility.checkEmail(user.email)
        if (Check)
        {
            return userRepo.updateUserByName(user.id!!, user);
        }
        else
        {
            println("Not found gmail.com please enter valid email")
        }
    }
    fun updatebyemail(user: User)
    {
        var Check = utility.checkEmail(user.email)
        if(Check)
        return userRepo.updateUserByEmail(user.id!!, user);
        else
            println("Not found gmail.com please enter valid email")
    }
    fun deleteuserbyname(user: String)
    {
        return userRepo.deleteUserByName(user)
    }
    fun deleteuserbyemail(user:String)
    {
        return userRepo.deleteUserByEmail(user)
    }
}
object utility
{
    fun checkEmail(email: String): Boolean
    {
        var chars=email.toCharArray()
        for(i in chars.indices){
            if(chars[i]=='@')
            {
                var value:String=email.substring(i,email.length)
                println(value);
                if(value=="@gmail.com")
                {
                    println("Trigeered compare")
                    return true
                }
            }
        }
        return false
    }
}