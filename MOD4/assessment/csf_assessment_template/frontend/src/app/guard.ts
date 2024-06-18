import { ActivatedRouteSnapshot, CanDeactivateFn, Router, RouterStateSnapshot, UrlTree } from "@angular/router"
import { PictureComponent } from "./views/picture.component"
import { Observable } from "rxjs"
import { inject } from "@angular/core"



export const leavePicture: CanDeactivateFn<PictureComponent> = 
(comp: PictureComponent, route: ActivatedRouteSnapshot, state: RouterStateSnapshot)
: boolean |  Promise<boolean> | Observable<boolean> => {
    
  const router = inject(Router)

  const navigateToHome = () => {
      router.navigateByUrl('/');
      return false;
    }
    
    if (comp.confirm()) {
      const confirmed = confirm('You have not saved your form. Are you sure?');
      return confirmed ? navigateToHome() : false;
    }

    console.log("route guard not working")
  return true;
    
  // if ( comp.confirm()) {
  //     return confirm("you have nto save are you sure?")
  // }

  // return router.parseUrl('/dog/mastif')
        
}




