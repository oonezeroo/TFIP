import { ActivatedRoute, ActivatedRouteSnapshot, CanActivateFn, CanDeactivateFn, Router, RouterStateSnapshot, UrlTree } from "@angular/router";
import { Observable } from "rxjs";
import { PolarbearComponent } from "./polarbear.component";
import { inject } from "@angular/core";

// route guard
export const enterPolarBear: CanActivateFn= 
    (route: ActivatedRouteSnapshot, state: RouterStateSnapshot): boolean | Promise<boolean> | Observable<boolean> => {
        // cannot use constructor, use inject
        return confirm('Are you sure you wish to see the polar bears?') // confirm returns true or false
    }


    export const leavePolarBear: CanDeactivateFn<PolarbearComponent> = 
    (comp: PolarbearComponent, route: ActivatedRouteSnapshot, state: RouterStateSnapshot): boolean | UrlTree | Promise<boolean | UrlTree> | Observable<boolean | UrlTree> => {
        
        const router = inject(Router)

        const navigateToMastiff = () => {
            router.navigateByUrl('/dog/mastiff');
            return false;
          }
          
          if (comp.isFormDirty()) {
            const confirmed = confirm('You have not saved your form. Are you sure?');
            return confirmed ? navigateToMastiff() : false;
          }
      
          return true;
          
        // if ( comp.isFormDirty()) {
        //     return confirm("you have nto save are you sure?")
        // }

        // return router.parseUrl('/dog/mastif')
            
    }