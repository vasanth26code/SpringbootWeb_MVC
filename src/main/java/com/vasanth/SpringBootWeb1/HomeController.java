package com.vasanth.SpringBootWeb1;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class HomeController {

    //model attribute value common for many pages that you want to display which is not dependent on a single method
    @ModelAttribute("sport")
    public String sportName()
    {
        return "Football";
    }


    //for calculator
//    @RequestMapping("/")
//    public String home()
//    {
//        System.out.println("home method called");
//        return "index.jsp";
//        return "index";
//    }

    @RequestMapping("/")
    public String addplayer()
    {
        System.out.println("addplayer home method called");
        return "addplayer";
    }


    //spring mvc controller model view is servlet/controller  model/data in java object    view/jsp/frontend
    //Both Model and Session are used to pass data between a controller and a view, but they serve different purposes and have different lifetimes.
    //
    //Model is preferred for passing temporary data to the view as it stores data only for the current request, making it lightweight while Session  keeps data across multiple requests, consuming memory until the session expires.
    //
    //- Use Session when you need to persist user-specific data and want data to remain across multiple pages.
    //
    //- Use the Model when you need to pass data to the view for one request-response cycle.

    // Springboot way of doing a servlet and using servletreq and session
//    @RequestMapping("add")
//    public String add(HttpServletRequest req, HttpSession session)
//    {
//        System.out.println("add method called");
//
//        int num1 = Integer.parseInt(req.getParameter("num1"));
//        int num2 = Integer.parseInt(req.getParameter("num2"));
//        int result = num1 +num2;
//        System.out.println(result);
//
//        session.setAttribute("result",result);
//
//        return "result.jsp";
//    }

    // spring framework way of creating a servlets
    //here using model for transferring data from controller to jsp/view

    //removed return result.jsp to result and made changes in app properties file
    // prefix is view folder location where html file is
    //suffix is extension

//    @RequestMapping("add")
//    public String add(@RequestParam("num1") int num, int num2, Model model)
//    {
//        System.out.println("add method called");
//        int result = num+num2;
//
//        model.addAttribute("result",result);
//
//        return "result";
//    }

    //same as above but using modelview obj instead of model to shorten the code

//    @RequestMapping("add")
//    public ModelAndView add(@RequestParam("num1") int num, int num2, ModelAndView mv)
//    {
//        System.out.println("add method called");
//        int result = num+num2;
//
//        mv.addObject("result",result);
//        mv.setViewName("result");
//
//        return mv;
//    }

    //for player class normal way next is using modelattribute to simplify below controller
//    @RequestMapping("addplayer")
//    public ModelAndView addPlayer(@RequestParam("pids") int pid, @RequestParam("pnames") String pname, ModelAndView mv)
//    {
//        System.out.println("add player method called");
//
//        Player player = new Player();
//        player.setPid(pid);
//        player.setPname(pname);
//
//        mv.addObject("player",player);
//        mv.setViewName("player");
//
//        return mv;
//    }

    //for player class using model attribute        what if player obj has 10 variables like id,name,number,.....
    //model attribute annotation and name play to use in jsp page
    //public String addPlayer(@ModelAttribute("play") Player player)

    //@modelattribute is not necessary
    @RequestMapping("addplayer")
    public String addPlayer(Player player)
    {
        System.out.println("add player method called");
        return "player";
    }



}
